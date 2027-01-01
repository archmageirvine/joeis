package irvine.oeis.a352;



/**
 * A352728 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, the binary expansions of n and a(n) have exactly one common run of consecutive 1's.
 * @author Gregory Morse
 */
public class A352728 extends A352725 {

  /** Construct the sequence. */
  public A352728() {
    super(1);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return commonRuns(n, k) == 1;
  }
}
