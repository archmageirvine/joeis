package irvine.oeis.a378;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a112.A112926;

/**
 * A378037 First differences of A112926 (smallest squarefree integer &gt; prime(n)).
 * @author Gregory Morse
 */
public class A378037 extends DifferenceSequence {

  /** Construct the sequence. */
  public A378037() {
    super(1, new A112926());
  }
}
