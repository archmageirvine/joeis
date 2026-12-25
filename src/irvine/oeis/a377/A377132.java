package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a015.A015083;
import irvine.oeis.transform.InvertTransform;

/**
 * A377132 The expansion of 1/(1 - G(x)*x), where G(x) is the ordinary generating function of the Carlitz-Riordan q-Catalan numbers for q = 2 (A015083).
 * @author Gregory Morse
 */
public class A377132 extends InvertTransform {

  /** Construct the sequence. */
  public A377132() {
    super(0, new PrependSequence(new A015083(), Z.ZERO));
  }
}
