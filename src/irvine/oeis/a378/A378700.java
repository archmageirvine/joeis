package irvine.oeis.a378;

import irvine.oeis.a286.A286708;
import irvine.oeis.transform.SquarefreeGapSequence;

/**
 * A378700 Number of k in A126706 between powerful numbers that are not prime powers.
 * @author Gregory Morse
 */
public class A378700 extends SquarefreeGapSequence {

  /** Construct the sequence. */
  public A378700() {
    super(1, new A286708().prepend(1), false);
  }
}
