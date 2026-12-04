package irvine.oeis.a245;

import irvine.oeis.PrependSequence;
import irvine.oeis.a018.A018252;
import irvine.oeis.a091.A091205;
import irvine.oeis.a091.A091242;
import irvine.oeis.memory.SequenceOrdinals;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A245813 Permutation of natural numbers induced when A091205 is restricted to {1} and binary codes for polynomials reducible over GF(2): a(1) = 1, a(n) = A062298(A091205(A091242(n-1))).
 * reducible over GF(2): a(1) = 1, a(n) = A062298(A091205(A091242(n-1))).
 * @author Gregory Morse
 */
public class A245813 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A245813() {
    super(1, new DirectTransformSequence(1, new A091205(), new PrependSequence(1, new A091242(), 1)),
      new SequenceOrdinals(new A018252())::count);
  }
}
