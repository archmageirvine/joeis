package irvine.oeis.a169;

/**
 * A169897 Number of distinct numbers i in the range 1 &lt;= i &lt;= n such that there is a number j in the range 1 &lt;= j &lt;= n for which the carryless product i*j equals n.
 * @author Gregory Morse
 */
public class A169897 extends A169891 {

  /** Construct the sequence. */
  public A169897() {
    super(false, Statistic.COUNT);
  }
}
