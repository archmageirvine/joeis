package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a034.A034856;

/**
 * A194040 Inverse permutation to A194038; contains every positive integer exactly once.
 * @author Gregory Morse
 */
public class A194040 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194040() {
    super(1, new A034856(), Mode.INVERSE);
  }
}
