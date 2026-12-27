package irvine.oeis.a286;

import irvine.oeis.a285.A285712;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286578 a(n) = A285712(A286577(n)).
 * @author Gregory Morse
 */
public class A286578 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286578() {
    super(1, new A285712(), new A286577());
  }
}
