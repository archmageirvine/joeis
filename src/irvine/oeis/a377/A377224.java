package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A377224 Number of ways to write n as x*(5*x+1) + y*(5*y+1)/2 + z*(5*z+1)/2, where x,y,z are integers with y*(5*y+1) &lt;= z*(5*z+1).
 * @author Gregory Morse
 */
public class A377224 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A377224() {
    super(0,
      2,
      k -> {
        final Z m = k.add(1).divide2();
        return m.multiply(m.multiply(5).add(k.isEven() ? 1 : -1)).divide2();
      },
      k -> {
        final Z m = k.add(1).divide2();
        return m.multiply(m.multiply(5).add(k.isEven() ? 1 : -1));
      });
  }
}
