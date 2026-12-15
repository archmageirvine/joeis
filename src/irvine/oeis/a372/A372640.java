package irvine.oeis.a372;

import irvine.oeis.BitHeapDefects;

/**
 * A372640 Number T(n,k) of defective (binary) heaps on n elements from the set {0,1} where k ancestor-successor pairs do not have the correct order; triangle T(n,k), n&gt;=0, read by rows.
 * @author Gregory Morse
 */
public class A372640 extends BitHeapDefects {

  /** Construct the sequence. */
  public A372640() {
    super(true, Integer.MAX_VALUE);
  }
}
