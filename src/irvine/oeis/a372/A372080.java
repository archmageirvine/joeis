package irvine.oeis.a372;

import irvine.oeis.FilterSequence;
import irvine.oeis.a373.A373390;

/**
 * A372080 The odd nonprime terms in A373390 in order of occurrence.
 * @author Gregory Morse
 */
public class A372080 extends FilterSequence {

  /** Construct the sequence. */
  public A372080() {
    super(1, new A373390(), ODD.and(NONPRIME));
  }
}
