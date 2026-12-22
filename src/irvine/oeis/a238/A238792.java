package irvine.oeis.a238;

import irvine.oeis.PalindromicPartitionCounts;

/**
 * A238792 Number of palindromic partitions of n such that (multiplicity of least part) = 2*(multiplicity of greatest part).
 * @author Gregory Morse
 */
public class A238792 extends PalindromicPartitionCounts {

  /** Construct the sequence. */
  public A238792() {
    super(1, 2, 1);
  }
}
