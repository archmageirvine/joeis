package irvine.oeis.a286;

import irvine.math.cr.CR;
import irvine.oeis.a280.A280135;

/**
 * A286016 Signed continued fraction expansion with all signs negative of tanh(1).
 * @author Gregory Morse
 */
public class A286016 extends A280135 {

  /** Construct the sequence. */
  public A286016() {
    super(CR.ONE.tanh());
  }
}
