package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A402179 Number of ordered pairs (x,y) modulo n satisfying x^2 == y^3 and (x+1)^2 == (y+1)^3 (mod n).
 * @author Sean A. Irvine
 */
public class A402179 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A402179() {
    super(1, (p, e) -> {
      if (Z.TWO.equals(p)) {
        if (e == 1) {
          return Z.TWO;
        } else if (e <= 3) {
          return Z.FOUR;
        } else {
          return Z.TWO.pow(e / 2);
        }
      } else if (Z.THREE.equals(p)) {
        if (e <= 3) {
          return Z.THREE.pow(e - 1);
        } else if (e <= 6) {
          return Z.THREE.pow(e - 2);
        } else {
          return Z.THREE.pow(e - (e - 1) / 2).add(81);
        }
      } else {
        return p.pow(e / 2).add(1).add(Functions.KRONECKER.z(-2, p));
      }
    });
  }
}
