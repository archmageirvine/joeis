package irvine.oeis.a334;

import java.util.function.Predicate;

import irvine.oeis.FilterSequence;
import irvine.oeis.a268.A268335;

/**
 * A334899 Bi-unitary practical numbers (A334898) that are not exponentially odd numbers (A268335).
 * @author Gregory Morse
 */
public class A334899 extends FilterSequence {

  /** Construct the sequence. */
  public A334899() {
    super(1, new A334898(), Predicate.not(new A268335()::is));
  }
}
