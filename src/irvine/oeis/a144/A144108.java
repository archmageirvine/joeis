package irvine.oeis.a144;

import irvine.oeis.a000.A000142;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144108 Eigentriangle based on A052186 (permutations without strong fixed points), row sums = n!.
 * @author Gregory Morse
 */
public class A144108 extends Eigentriangle {

  /** Construct the sequence. */
  public A144108() {
    super(0, new A000142(), Input.SUMS);
  }
}
