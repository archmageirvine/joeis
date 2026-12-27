package irvine.oeis.a119;

import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A119589 Natural numbers from 1 to 100 sorted lexicographically.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A119589 extends FiniteSequence {

  /** Construct the sequence. */
  public A119589() {
    super(1, FINITE, new Z[0]);
    IntStream.rangeClosed(1, 100).mapToObj(Integer::toString).sorted().forEach(s -> add(new Z(s)));
  }
}
