package irvine.oeis.a356;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A356930 Numbers whose prime indices have all odd prime indices. MM-numbers of finite multisets of finite multisets of odd numbers.
 * @author Gregory Morse
 */
public class A356930 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A356930() {
    super(true, p -> Arrays.stream(p).allMatch(v -> even(indices(v)) == 0));
  }
}
