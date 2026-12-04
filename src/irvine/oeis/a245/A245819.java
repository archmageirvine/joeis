package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.a018.A018252;
import irvine.oeis.a091.A091242;
import irvine.oeis.memory.SequenceOrdinals;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A245819 Permutation of natural numbers induced when A245703 is restricted to nonprime numbers: a(n) = 1+A091245(A245703(A018252(n))).
 * 1+A091245(A245703(A018252(n))).
 * @author Gregory Morse
 */
public class A245819 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A245819() {
    super(1, new DirectTransformSequence(1, new A245703(), new A018252()),
      new SequenceOrdinals(new A091242())::count);
  }

  @Override
  public Z next() {
    return super.next().add(1);
  }
}
