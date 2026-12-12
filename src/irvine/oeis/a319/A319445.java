package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A319445 Number of Eisenstein integers in a reduced system modulo n.
 * @author Gregory Morse
 */
public class A319445 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A319445() {
    super(1, (p, e) -> {
      if (p.equals(Z.THREE)) {
        return Z.THREE.pow(2L * e - 1).multiply2();
      }
      final Z q = p.mod(3) == 1 ? p.subtract(1).square() : p.square().subtract(1);
      return q.multiply(p.pow(2L * e - 2));
    });
  }
}
