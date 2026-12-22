package irvine.oeis.a109;

import irvine.oeis.a355.A355576;
import irvine.oeis.triangle.DirectArrayColumnSequence;

/**
 * A109061 To compute a(n) we first write down 9^n 1's in a row. Each row takes the rightmost 9th part of the previous row and each element in it equals sum of the elements of the previous row starting with the first of the rightmost 9th part. The single element in the last row is a(n).
 * @author Gregory Morse
 */
public class A109061 extends DirectArrayColumnSequence {

  /** Construct the sequence. */
  public A109061() {
    super(0, new A355576(), 9);
  }
}
