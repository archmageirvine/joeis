package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.a018.A018252;
import irvine.oeis.a091.A091204;
import irvine.oeis.a091.A091242;
import irvine.oeis.memory.SequenceOrdinals;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A245814 Permutation of natural numbers induced when A091204 is restricted to nonprime numbers: a(n) = 1+A091245(A091204(A018252(n))).
 * 1+A091245(A091204(A018252(n))).
 * @author Gregory Morse
 */
public class A245814 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A245814() {
    super(1, new DirectTransformSequence(1, new A091204(), new A018252()),
      new SequenceOrdinals(new A091242())::count);
  }

  @Override
  public Z next() {
    return super.next().add(1);
  }
}
