package irvine.oeis.a370;

import irvine.oeis.a002.A002628;
import irvine.oeis.a132.A132647;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A370392 Number of permutations of [n] whose longest block is of length 3. A block of a permutation is a maximal sequence of consecutive integers which appear in consecutive positions.
 * @author Gregory Morse
 */
public class A370392 extends PairTransformSequence {

  /** Construct the sequence. */
  public A370392() {
    super(0, new A002628(), new A132647(), (n, u, v) -> v.subtract(u));
  }
}
