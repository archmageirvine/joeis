package irvine.oeis.a322;

import irvine.oeis.FactorizationPairs;

/**
 * A322437 Number of unordered pairs of factorizations of n into factors &gt; 1 where no factor of one divides any factor of the other.
 * @author Gregory Morse
 */
public class A322437 extends FactorizationPairs {

  /** Construct the sequence. */
  public A322437() {
    super(false, true);
  }
}
