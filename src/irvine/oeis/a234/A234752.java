package irvine.oeis.a234;

import irvine.oeis.a091.A091242;
import irvine.oeis.memory.SequenceOrdinals;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A234752 Binary encodings of reducible polynomials over GF(2)that are fixed by blue code: a(n) = A091242(A234749(n)).
 * A091242(A234749(n)).
 * @author Gregory Morse
 */
public class A234752 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A234752() {
    super(1, new A234749(), new SequenceOrdinals(new A091242())::at);
  }
}
