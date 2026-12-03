package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.oeis.a001.A001694;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323333 The Euler phi function values of the powerful numbers, A000010(A001694(n)).
 * @author Gregory Morse
 */
public class A323333 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A323333() {
    super(1, new A001694(), Functions.PHI::z);
  }
}
