package irvine.oeis.a395;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A395356 a(n) = |A395355(n)| - |A395355(n-1)|.
 * @author Gregory Morse
 */
public class A395356 extends DifferenceSequence {

  /** Construct the sequence. */
  public A395356() {
    super(1, new SimpleTransformSequence(0, new A395355(), Z::abs));
  }
}
