package irvine.oeis.a152;

/**
 * A152667 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} having k runs of even entries (n &gt;= 2, 1 &lt;= k &lt;= floor(n/2)). For example, the permutation 321756498 has 3 runs of even entries: 2, 64 and 8.
 * @author Gregory Morse
 */
public class A152667 extends A152666 {

  /** Construct the sequence. */
  public A152667() {
    super(false);
  }
}
