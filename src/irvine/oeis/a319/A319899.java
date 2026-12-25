package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A319899 Numbers whose number of prime factors with multiplicity (A001222) is the number of distinct prime factors (A001221) in the product of the prime indices (A003963).
 * @author Gregory Morse
 */
public class A319899 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A319899() {
    super(true, p -> p.length == Functions.OMEGA.i(product(p)));
  }
}
