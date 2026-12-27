package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165775 n + (least square &gt;= n), i.e., n + A048761(n).
 * @author Gregory Morse
 */
public class A165775 extends LambdaSequence {

  /** Construct the sequence. */
  public A165775() {
    super(0, n ->
      (Z.valueOf(n).isZero() ? Z.ZERO : Z.valueOf(n).subtract(1).sqrt().add(1)).square().add(n));
  }
}
