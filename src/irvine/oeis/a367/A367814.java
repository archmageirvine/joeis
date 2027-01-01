package irvine.oeis.a367;



/**
 * A367814 Lexicographically earliest sequence of distinct nonnegative terms such that the Levenshtein distance (Ld) between a(n) and a(n+1) is equal to 4.
 * @author Gregory Morse
 */
public class A367814 extends A367812 {

  /** Construct the sequence. */
  public A367814() {
    super(0, (s, t) -> 4);
  }
}
