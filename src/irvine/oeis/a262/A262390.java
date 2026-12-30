package irvine.oeis.a262;

import irvine.oeis.FilterSequence;

/**
 * A262390 Subsequence of terms starting with 1 in A262356.
 * @author Gregory Morse
 */
public class A262390 extends FilterSequence {

  /** Construct the sequence. */
  public A262390() {
    super(1, new A262356(), t -> t.toString().startsWith("1"));
  }
}
