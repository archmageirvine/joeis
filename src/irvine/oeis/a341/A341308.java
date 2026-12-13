package irvine.oeis.a341;

import irvine.oeis.a209.A209246;
import irvine.oeis.a249.A249223;

/**
 * A341308 Row sums of triangle A249223.
 * @author Gregory Morse
 */
public class A341308 extends A209246 {

  /** Construct the sequence. */
  public A341308() {
    super(new A249223());
  }
}
