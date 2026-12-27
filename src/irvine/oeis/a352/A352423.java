package irvine.oeis.a352;

import irvine.oeis.a030.A030078;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A352423 Numbers that are the sum of some number of consecutive prime cubes.
 * @author Gregory Morse
 */
public class A352423 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A352423() {
    super(1, new A030078(), 1, k -> k > 0);
  }
}
