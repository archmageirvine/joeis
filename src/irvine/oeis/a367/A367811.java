package irvine.oeis.a367;



/**
 * A367811 Lexicographically earliest sequence of distinct positive terms such that the Levenshtein distance (Ld) between a(n) and a(n+1) is equal to the first digit of a(n+1).
 * @author Gregory Morse
 */
public class A367811 extends A367812 {

  /** Construct the sequence. */
  public A367811() {
    super(1, (s, t) -> t.charAt(0) - '0');
  }
}
