package irvine.oeis.a209;

import java.time.Month;
import java.util.Arrays;

import irvine.oeis.FiniteSequence;

/**
 * A209924 Concatenation of the months' names spelled in English, with 1=A, 2=B,..., 26=Z.
 * @author Georg Fischer
 */
public class A209924 extends FiniteSequence {

  /** Construct the sequence. */
  public A209924() {
    super(1, FINITE, Arrays.stream(Month.values()).flatMapToInt(m -> m.name().chars()).map(c -> c - 'A' + 1).toArray());
  }
}
