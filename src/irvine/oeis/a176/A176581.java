package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A176581 n^3+Smallest square, (Smallest square &gt;= n^3).
 * @author Gregory Morse
 */
public class A176581 extends LambdaSequence {

  /** Construct the sequence. */
  public A176581() {
    super(0, n ->
      Z.valueOf(n).pow(3).add((Z.valueOf(n).pow(3).isZero() ? Z.ZERO : Z.valueOf(n).pow(3)
        .subtract(1).sqrt().add(1)).square()));
  }
}
