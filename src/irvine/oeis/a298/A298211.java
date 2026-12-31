package irvine.oeis.a298;

/**
 * A298211 Smallest n such that A001353(a(n)) == 0 (mod n), i.e., x=A001075(a(n)) and y=A001353(a(n)) is the fundamental solution of the Pell equation x^2 - 3*(n*y)^2 = 1.
 * @author Gregory Morse
 */
public class A298211 extends A298210 {

  /** Construct the sequence. */
  public A298211() {
    super(2, 1);
  }
}
