package irvine.oeis.a105;

/**
 * A105246 A nonsense sequence.
 * @author Gregory Morse
 */
public class A105246 extends A105242 {

  /** Construct the sequence. */
  public A105246() {
    super(new int[][] {{0, 1, 1}, {1, 1, 2}, {1, 2, 4}}, new int[][] {{1, 1, 1}, {0, 0, 1}, {0, 1, 0}});
  }
}
