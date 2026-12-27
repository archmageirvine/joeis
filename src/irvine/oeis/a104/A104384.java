package irvine.oeis.a104;

import irvine.oeis.a161.A161407;

/**
 * A104384 Number of partitions of triangular numbers n*(n+1)/2 into (n-2) distinct parts for n&gt;=3.
 * @author Gregory Morse
 */
public class A104384 extends A161407 {

  /** Construct the sequence. */
  public A104384() {
    // Removing the staircase 1,...,n-2 leaves weight 2n-1.
    super(3, n -> 2 * n - 1, n -> n - 2);
  }
}
