package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325377
 * @author Gregory Morse
 */
public class A325377 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A325377() {
    super(1, new A228058(), Functions.ALIQUOT::z);
  }
}
