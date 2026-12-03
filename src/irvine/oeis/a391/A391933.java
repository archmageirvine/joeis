package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A391933 Prime products of the residue vectors in A391930.
 * @author Gregory Morse
 */
public class A391933 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A391933() {
    super(0, new A391930(), Functions.PRIMORIAL_BASE_EXP::z);
  }
}
