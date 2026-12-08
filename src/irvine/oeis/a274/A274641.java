package irvine.oeis.a274;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A274641 Counterclockwise square spiral constructed by greedy algorithm, so that each row, column, and diagonal contains distinct numbers. Start with 0 (so in this version a(n) = A274640(n) - 1).
 * contains distinct numbers. Start with 0 (so in this version a(n) = A274640(n) - 1).
 * @author Gregory Morse
 */
public class A274641 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A274641() {
    super(0, new A274640(), k -> k.add(-1));
  }
}
