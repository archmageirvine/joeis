package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a052.A052905;

/**
 * A194047 Inverse permutation to A194046; contains every positive integer exactly once.
 * @author Gregory Morse
 */
public class A194047 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194047() {
    super(1, new A052905(), Mode.INVERSE);
  }
}
