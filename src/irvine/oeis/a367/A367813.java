package irvine.oeis.a367;



/**
 * A367813 Lexicographically earliest sequence of distinct nonnegative terms such that the Levenshtein distance (Ld) between a(n) and a(n+1) is equal to 3.
 * @author Gregory Morse
 */
public class A367813 extends A367812 {

  /** Construct the sequence. */
  public A367813() {
    super(0, (s, t) -> 3);
  }
}
