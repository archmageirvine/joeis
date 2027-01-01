package irvine.oeis.a352;



/**
 * A352726 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, the binary expansions of n and a(n) have no common runs of consecutive 1's.
 * @author Gregory Morse
 */
public class A352726 extends A352725 {

  /** Construct the sequence. */
  public A352726() {
    super(0);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return commonRuns(n, k) == 0;
  }
}
