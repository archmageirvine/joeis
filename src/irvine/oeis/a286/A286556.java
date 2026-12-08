package irvine.oeis.a286;

import irvine.oeis.a006.A006068;
import irvine.oeis.a252.A252754;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A286556 Permutation of nonnegative integers: a(n) = A006068(A252754(n)).
 * @author Gregory Morse
 */
public class A286556 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A286556() {
    super(1, new A252754(), new A006068()::a);
  }
}
