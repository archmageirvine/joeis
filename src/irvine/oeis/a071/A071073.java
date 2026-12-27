package irvine.oeis.a071;

/**
 * A071073 Minimal "multiples of 3" set in base 10.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A071073 extends A071072 {

  /** Construct the sequence. */
  public A071073() {
    // Among three digits, one is 0 mod 3, two have opposite residues, or all agree.
    super(3, 1000);
  }
}
