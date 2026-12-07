package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.oeis.a001.A001694;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323332 The Dedekind psi function values of the powerful numbers, A001615(A001694(n)).
 * @author Gregory Morse
 */
public class A323332 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A323332() {
    super(1, new A001694(), Functions.DEDEKIND_PSI::z);
  }
}
