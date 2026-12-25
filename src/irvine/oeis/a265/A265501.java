package irvine.oeis.a265;

import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005153;

/**
 * A265501 Practical numbers that are squarefree.
 * @author Gregory Morse
 */
public class A265501 extends FilterSequence {

  /** Construct the sequence. */
  public A265501() {
    super(1, new A005153(), SQUAREFREE);
  }
}
