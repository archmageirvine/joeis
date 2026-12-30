package irvine.oeis.a368;

/**
 * A368512 Number of ordered partitions of an n-set into blocks of size &lt;= n/2.
 * @author Gregory Morse
 */
public class A368512 extends A368511 {

  @Override
  protected int limit(final int n) {
    return n / 2;
  }
}
