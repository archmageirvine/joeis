package irvine.oeis.a326;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A326847 Heinz numbers of integer partitions of m &gt;= 0 using divisors of m whose length also divides m.
 * @author Gregory Morse
 */
public class A326847 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A326847() {
    super(false, p -> sum(p) % lcm(p) == 0 && sum(p) % p.length == 0);
  }
}
