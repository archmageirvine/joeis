package irvine.oeis.a298;

/**
 * A298212 Smallest n such that A060645(a(n)) = 0 (mod n), i.e., x=A023039(a(n)) and y=A060645(a(n)) is the fundamental solution of the Pell equation x^2 - 5*(n*y)^2 = 1.
 * @author Gregory Morse
 */
public class A298212 extends A298210 {

  /** Construct the sequence. */
  public A298212() {
    super(9, 4);
  }
}
