package irvine.oeis.a153;

import irvine.math.partition.IntegerPartition;
import irvine.oeis.HeinzWords;

/**
 * A153452 a(1) = 1; if n &gt; 1, then a(n) = Sum_{prime q |n} a(n*q' /q), where q' = prevprime(q) for q&gt;2 and 2' = 1.
 * @author Gregory Morse
 */
public class A153452 extends HeinzWords {

  /** Construct the sequence. */
  public A153452() {
    super(IntegerPartition::numStandardYoungTableaux);
  }
}
