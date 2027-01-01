package irvine.oeis.a367;



/**
 * A367810 Lexicographically earliest sequence of distinct positive terms not ending in 0 such that the Levenshtein distance (Ld) between a(n) and a(n+1) is equal to the last digit of a(n).
 * @author Gregory Morse
 */
public class A367810 extends A367812 {

  /** Construct the sequence. */
  public A367810() {
    super(1, (s, t) -> t.endsWith("0") ? -1 : s.charAt(s.length() - 1) - '0');
  }
}
