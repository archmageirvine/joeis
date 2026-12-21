package irvine.oeis.a322;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A322911 Numbers whose prime indices are all powers of the same squarefree number.
 * @author Gregory Morse
 */
public class A322911 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A322911() {
    super(true, p -> squareFree(A322901.base(p[0])) && Arrays.stream(p).filter(v -> v != 1).map(A322901::base).distinct().count() <= 1);
  }
}
