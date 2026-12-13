package irvine.oeis.a169;

/**
 * A169899 Carryless sum of {distinct numbers i in the range 1 &lt;= i &lt;= n such that there is a number j in the range 1 &lt;= j &lt;= n for which the carryless product i*j equals n}.
 * @author Gregory Morse
 */
public class A169899 extends A169891 {

  /** Construct the sequence. */
  public A169899() {
    super(false, Statistic.CARRYLESS_SUM);
  }
}
