package irvine.oeis.a133;

import irvine.oeis.PhiSigmaFunctions;
import irvine.oeis.a023.A023758;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A133797
 * @author Gregory Morse
 */
public class A133797 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A133797() {
    super(1, new A023758(), PhiSigmaFunctions::sigmaPhi);
  }
}
