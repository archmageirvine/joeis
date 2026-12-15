package irvine.oeis.a370;

import irvine.oeis.BitHeapDefects;

/**
 * A370484 Number T(n,k) of defective (binary) heaps on n elements from the set {0,1} with k defects; triangle T(n,k), n&gt;=0, read by rows.
 * @author Gregory Morse
 */
public class A370484 extends BitHeapDefects {

  /** Construct the sequence. */
  public A370484() {
    super(false, Integer.MAX_VALUE);
  }
}
