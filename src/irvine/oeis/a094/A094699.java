package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a000.A000041;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A094699 Number of prime partition numbers &lt;= n-th partition number.
 * @author Gregory Morse
 */
public class A094699 extends PartialSumSequence {

  /** Construct the sequence. */
  public A094699() {
    super(0, new SimpleTransformSequence(new A000041(), p -> p.isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
