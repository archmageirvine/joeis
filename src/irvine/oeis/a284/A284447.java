package irvine.oeis.a284;

import irvine.oeis.a092.A092569;
import irvine.oeis.a258.A258996;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A284447 Permutation of the positive integers: a(n) = A258996(A092569(n)) = A092569(A258996(n)).
 * @author Gregory Morse
 */
public class A284447 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A284447() {
    super(1, new A258996(), new A092569()::a);
  }
}
