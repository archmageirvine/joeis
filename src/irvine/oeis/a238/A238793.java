package irvine.oeis.a238;

import irvine.oeis.PalindromicPartitionCounts;

/**
 * A238793 Number of palindromic partitions of n such that 2*(multiplicity of least part) = (multiplicity of greatest part).
 * @author Gregory Morse
 */
public class A238793 extends PalindromicPartitionCounts {

  /** Construct the sequence. */
  public A238793() {
    super(1, 1, 2);
  }
}
